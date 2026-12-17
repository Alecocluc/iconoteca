package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DoDisturbOff: ImageVector
    get() {
        if (_DoDisturbOff != null) {
            return _DoDisturbOff!!
        }
        _DoDisturbOff = ImageVector.Builder(
            name = "DoDisturbOff",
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
                horizontalLineToRelative(-0.88f)
                lineToRelative(4.33f, 4.33f)
                arcTo(9.9f, 9.9f, 0f, false, false, 22f, 12f)
                curveToRelative(0f, -5.52f, -4.48f, -10f, -10f, -10f)
                arcToRelative(9.9f, 9.9f, 0f, false, false, -5.33f, 1.55f)
                lineTo(14.12f, 11f)
                horizontalLineTo(17f)
                close()
                moveToRelative(4.17f, 9.88f)
                lineTo(3.12f, 2.83f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(2.07f, 2.07f)
                arcTo(9.975f, 9.975f, 0f, false, false, 2f, 12f)
                curveToRelative(0f, 5.52f, 4.48f, 10f, 10f, 10f)
                curveToRelative(2.11f, 0f, 4.07f, -0.66f, 5.68f, -1.78f)
                lineToRelative(2.07f, 2.07f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                curveToRelative(0.4f, -0.39f, 0.4f, -1.02f, 0.01f, -1.41f)
                close()
                moveTo(7f, 13f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1.46f)
                lineToRelative(2f, 2f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _DoDisturbOff!!
    }

@Suppress("ObjectPropertyName")
private var _DoDisturbOff: ImageVector? = null
