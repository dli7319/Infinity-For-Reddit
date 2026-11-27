package ml.docilealligator.infinityforreddit.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;

import androidx.appcompat.widget.AppCompatEditText;
import androidx.preference.PreferenceManager;

import ml.docilealligator.infinityforreddit.utils.SharedPreferencesUtils;

/**
 * EditText that asks the IME for an incognito keyboard (no learning/recording)
 * when the user enables the Incognito Keyboard option.
 */
public class IncognitoEditText extends AppCompatEditText {

    public IncognitoEditText(Context context) {
        super(context);
        applyIncognitoKeyboard(context);
    }

    public IncognitoEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        applyIncognitoKeyboard(context);
    }

    public IncognitoEditText(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        applyIncognitoKeyboard(context);
    }

    private void applyIncognitoKeyboard(Context context) {
        boolean enabled = PreferenceManager.getDefaultSharedPreferences(context)
                .getBoolean(SharedPreferencesUtils.INCOGNITO_KEYBOARD, false);
        if (enabled) {
            setImeOptions(getImeOptions() | EditorInfo.IME_FLAG_NO_PERSONALIZED_LEARNING);
        }
    }
}
