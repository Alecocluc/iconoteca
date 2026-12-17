package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DoNotDisturbOff: ImageVector
    get() {
        if (_DoNotDisturbOff != null) {
            return _DoNotDisturbOff!!
        }
        _DoNotDisturbOff = ImageVector.Builder(
            name = "DoNotDisturbOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 11f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1.17f)
                lineToRelative(4.51f, 4.51f)
                arcTo(9.91f, 9.91f, 0f, false, false, 22f, 12f)
                curveToRelative(0f, -5.52f, -4.48f, -10f, -10f, -10f)
                curveToRelative(-2.04f, 0f, -3.93f, 0.61f, -5.51f, 1.66f)
                lineTo(13.83f, 11f)
                horizontalLineTo(17f)
                close()
                moveTo(2.1f, 4.93f)
                lineToRelative(1.56f, 1.56f)
                curveToRelative(-1.37f, 2.07f, -2f, 4.68f, -1.48f, 7.45f)
                curveToRelative(0.75f, 3.95f, 3.92f, 7.13f, 7.88f, 7.88f)
                curveToRelative(2.77f, 0.52f, 5.38f, -0.1f, 7.45f, -1.48f)
                lineToRelative(1.56f, 1.56f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                curveToRelative(-0.39f, 0.4f, -0.39f, 1.03f, 0f, 1.42f)
                close()
                moveTo(7f, 11f)
                horizontalLineToRelative(1.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _DoNotDisturbOff!!
    }

@Suppress("ObjectPropertyName")
private var _DoNotDisturbOff: ImageVector? = null
