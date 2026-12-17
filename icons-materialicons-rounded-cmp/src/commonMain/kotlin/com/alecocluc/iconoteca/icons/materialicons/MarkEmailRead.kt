package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MarkEmailRead: ImageVector
    get() {
        if (_MarkEmailRead != null) {
            return _MarkEmailRead!!
        }
        _MarkEmailRead = ImageVector.Builder(
            name = "MarkEmailRead",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.05f, 21.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-2.12f, -2.12f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(3.54f, -3.54f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, 1.41f)
                lineToRelative(-4.24f, 4.25f)
                close()
                moveTo(12.08f, 20f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(6.68f)
                arcTo(6.995f, 6.995f, 0f, false, false, 12f, 19f)
                curveToRelative(0f, 0.34f, 0.03f, 0.67f, 0.08f, 1f)
                close()
                moveToRelative(-0.61f, -7.33f)
                curveToRelative(0.32f, 0.2f, 0.74f, 0.2f, 1.06f, 0f)
                lineToRelative(7.07f, -4.42f)
                arcToRelative(0.85f, 0.85f, 0f, true, false, -0.9f, -1.44f)
                lineTo(12f, 11f)
                lineTo(5.3f, 6.81f)
                arcToRelative(0.85f, 0.85f, 0f, true, false, -0.9f, 1.44f)
                lineToRelative(7.07f, 4.42f)
                close()
            }
        }.build()
        return _MarkEmailRead!!
    }

@Suppress("ObjectPropertyName")
private var _MarkEmailRead: ImageVector? = null
