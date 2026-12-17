package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Certificate16: ImageVector
    get() {
        if (_Certificate16 != null) {
            return _Certificate16!!
        }
        _Certificate16 = ImageVector.Builder(
            name = "Certificate16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6.62f)
                arcToRelative(3.97f, 3.97f, 0f, false, false, 0f, -6f)
                horizontalLineToRelative(4.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4f)
                curveToRelative(-1.2f, 0f, -2.27f, 0.54f, -3f, 1.38f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(6.5f, 7f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(4f, 12f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
                moveToRelative(-2f, 2.5f)
                verticalLineToRelative(-2.06f)
                curveToRelative(0.6f, 0.35f, 1.27f, 0.56f, 2f, 0.56f)
                reflectiveCurveToRelative(1.4f, -0.21f, 2f, -0.56f)
                verticalLineToRelative(2.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.26f, 0.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.52f, -0.02f)
                lineTo(4f, 14.1f)
                lineToRelative(-1.22f, 0.81f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 14.5f)
                close()
            }
        }.build()
        return _Certificate16!!
    }

@Suppress("ObjectPropertyName")
private var _Certificate16: ImageVector? = null
