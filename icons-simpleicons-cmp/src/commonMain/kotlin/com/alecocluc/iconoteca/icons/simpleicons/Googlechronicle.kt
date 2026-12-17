package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlechronicle: ImageVector
    get() {
        if (_Googlechronicle != null) {
            return _Googlechronicle!!
        }
        _Googlechronicle = ImageVector.Builder(
            name = "Googlechronicle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(2.719f, 4.812f)
                lineToRelative(4.812f, 3f)
                verticalLineToRelative(4f)
                lineToRelative(-4.812f, 3f)
                close()
                moveToRelative(0f, 10f)
                lineToRelative(4.812f, -3f)
                verticalLineToRelative(9.375f)
                lineToRelative(-3.914f, -2.389f)
                arcToRelative(1.875f, 1.875f, 0f, false, true, -0.898f, -1.6f)
                close()
                moveTo(2.719f, 0f)
                horizontalLineToRelative(18.562f)
                verticalLineToRelative(4.812f)
                horizontalLineTo(2.719f)
                close()
                moveToRelative(4.812f, 21.188f)
                lineToRelative(13.75f, -8.594f)
                verticalLineToRelative(4.618f)
                curveToRelative(0f, 0.626f, -0.323f, 1.208f, -0.854f, 1.539f)
                lineTo(12f, 24f)
                close()
            }
        }.build()
        return _Googlechronicle!!
    }

@Suppress("ObjectPropertyName")
private var _Googlechronicle: ImageVector? = null
