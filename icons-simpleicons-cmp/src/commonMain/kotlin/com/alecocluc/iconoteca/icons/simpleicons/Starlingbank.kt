package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Starlingbank: ImageVector
    get() {
        if (_Starlingbank != null) {
            return _Starlingbank!!
        }
        _Starlingbank = ImageVector.Builder(
            name = "Starlingbank",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
                close()
                moveToRelative(2.738f, 3.822f)
                horizontalLineToRelative(0.666f)
                verticalLineToRelative(2.724f)
                horizontalLineToRelative(-0.666f)
                arcToRelative(4.794f, 4.794f, 0f, false, false, -4.789f, 4.788f)
                verticalLineTo(12f)
                horizontalLineTo(7.226f)
                verticalLineToRelative(-0.666f)
                curveToRelative(0f, -4.142f, 3.37f, -7.512f, 7.512f, -7.512f)
                close()
                moveTo(14.05f, 12f)
                horizontalLineToRelative(2.723f)
                verticalLineToRelative(0.666f)
                curveToRelative(0f, 4.142f, -3.37f, 7.512f, -7.512f, 7.512f)
                horizontalLineToRelative(-0.666f)
                verticalLineToRelative(-2.724f)
                horizontalLineToRelative(0.666f)
                arcToRelative(4.794f, 4.794f, 0f, false, false, 4.789f, -4.788f)
                close()
            }
        }.build()
        return _Starlingbank!!
    }

@Suppress("ObjectPropertyName")
private var _Starlingbank: ImageVector? = null
