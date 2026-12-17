package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Checklist: ImageVector
    get() {
        if (_Checklist != null) {
            return _Checklist!!
        }
        _Checklist = ImageVector.Builder(
            name = "Checklist",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 661f)
                lineTo(380f, 503f)
                quadTo(389f, 494f, 401f, 494.5f)
                quadTo(413f, 495f, 422.39f, 504f)
                quadTo(431f, 513f, 431f, 525f)
                quadTo(431f, 537f, 422f, 546f)
                lineTo(243f, 725f)
                quadTo(234f, 734f, 222f, 734f)
                quadTo(210f, 734f, 201f, 725f)
                lineTo(101f, 625f)
                quadTo(92f, 616f, 92f, 604f)
                quadTo(92f, 592f, 101f, 583f)
                quadTo(110f, 574f, 122f, 574.5f)
                quadTo(134f, 575f, 143f, 583f)
                lineTo(222f, 661f)
                close()
                moveTo(222f, 341f)
                lineTo(380f, 183f)
                quadTo(389f, 174f, 401f, 174.5f)
                quadTo(413f, 175f, 422.39f, 184f)
                quadTo(431f, 193f, 431f, 205f)
                quadTo(431f, 217f, 422f, 226f)
                lineTo(243f, 405f)
                quadTo(234f, 414f, 222f, 414f)
                quadTo(210f, 414f, 201f, 405f)
                lineTo(101f, 305f)
                quadTo(92f, 296f, 92f, 284f)
                quadTo(92f, 272f, 101f, 263f)
                quadTo(110f, 254f, 122f, 254.5f)
                quadTo(134f, 255f, 143f, 263f)
                lineTo(222f, 341f)
                close()
                moveTo(550f, 670f)
                quadTo(537.25f, 670f, 528.63f, 661.32f)
                quadTo(520f, 652.65f, 520f, 639.82f)
                quadTo(520f, 627f, 528.63f, 618.5f)
                quadTo(537.25f, 610f, 550f, 610f)
                lineTo(850f, 610f)
                quadTo(862.75f, 610f, 871.38f, 618.68f)
                quadTo(880f, 627.35f, 880f, 640.18f)
                quadTo(880f, 653f, 871.38f, 661.5f)
                quadTo(862.75f, 670f, 850f, 670f)
                lineTo(550f, 670f)
                close()
                moveTo(550f, 350f)
                quadTo(537.25f, 350f, 528.63f, 341.32f)
                quadTo(520f, 332.65f, 520f, 319.82f)
                quadTo(520f, 307f, 528.63f, 298.5f)
                quadTo(537.25f, 290f, 550f, 290f)
                lineTo(850f, 290f)
                quadTo(862.75f, 290f, 871.38f, 298.68f)
                quadTo(880f, 307.35f, 880f, 320.18f)
                quadTo(880f, 333f, 871.38f, 341.5f)
                quadTo(862.75f, 350f, 850f, 350f)
                lineTo(550f, 350f)
                close()
            }
        }.build()
        return _Checklist!!
    }

@Suppress("ObjectPropertyName")
private var _Checklist: ImageVector? = null
