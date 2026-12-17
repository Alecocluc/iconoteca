package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.LabProfile: ImageVector
    get() {
        if (_LabProfile != null) {
            return _LabProfile!!
        }
        _LabProfile = ImageVector.Builder(
            name = "LabProfile",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 470f)
                lineTo(640f, 470f)
                lineTo(640f, 410f)
                lineTo(320f, 410f)
                lineTo(320f, 470f)
                close()
                moveTo(320f, 310f)
                lineTo(640f, 310f)
                lineTo(640f, 250f)
                lineTo(320f, 250f)
                lineTo(320f, 310f)
                close()
                moveTo(800f, 838f)
                lineTo(594f, 570f)
                lineTo(160f, 570f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 838f)
                close()
                moveTo(160f, 880f)
                lineTo(160f, 630f)
                lineTo(565f, 630f)
                lineTo(756f, 880f)
                lineTo(160f, 880f)
                close()
            }
        }.build()
        return _LabProfile!!
    }

@Suppress("ObjectPropertyName")
private var _LabProfile: ImageVector? = null
