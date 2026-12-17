package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DisabledByDefault: ImageVector
    get() {
        if (_DisabledByDefault != null) {
            return _DisabledByDefault!!
        }
        _DisabledByDefault = ImageVector.Builder(
            name = "DisabledByDefault",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                close()
                moveToRelative(13.3f, 11.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineTo(12f, 13.41f)
                lineTo(9.11f, 16.3f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, -1.41f)
                lineTo(10.59f, 12f)
                lineTo(7.7f, 9.11f)
                arcTo(0.996f, 0.996f, 0f, true, true, 9.11f, 7.7f)
                lineTo(12f, 10.59f)
                lineToRelative(2.89f, -2.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, 1.41f)
                lineTo(13.41f, 12f)
                lineToRelative(2.89f, 2.88f)
                curveToRelative(0.38f, 0.39f, 0.38f, 1.03f, 0f, 1.41f)
                close()
            }
        }.build()
        return _DisabledByDefault!!
    }

@Suppress("ObjectPropertyName")
private var _DisabledByDefault: ImageVector? = null
