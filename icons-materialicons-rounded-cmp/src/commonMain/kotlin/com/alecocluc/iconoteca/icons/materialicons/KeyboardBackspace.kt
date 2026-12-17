package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.KeyboardBackspace: ImageVector
    get() {
        if (_KeyboardBackspace != null) {
            return _KeyboardBackspace!!
        }
        _KeyboardBackspace = ImageVector.Builder(
            name = "KeyboardBackspace",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 11f)
                horizontalLineTo(6.83f)
                lineToRelative(2.88f, -2.88f)
                arcTo(0.996f, 0.996f, 0f, true, false, 8.3f, 6.71f)
                lineTo(3.71f, 11.3f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineTo(8.3f, 17.3f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(6.83f, 13f)
                horizontalLineTo(20f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                close()
            }
        }.build()
        return _KeyboardBackspace!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardBackspace: ImageVector? = null
