package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Balloon12: ImageVector
    get() {
        if (_Balloon12 != null) {
            return _Balloon12!!
        }
        _Balloon12 = ImageVector.Builder(
            name = "Balloon12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 1f)
                curveTo(7.41f, 1f, 9f, 2.48f, 9f, 4.36f)
                curveToRelative(0f, 1.24f, -0.46f, 2.38f, -1.1f, 3.21f)
                arcTo(3.65f, 3.65f, 0f, false, true, 6f, 8.94f)
                verticalLineToRelative(0.46f)
                curveToRelative(0f, 0.22f, 0.18f, 0.4f, 0.4f, 0.4f)
                horizontalLineToRelative(1.2f)
                curveToRelative(0.77f, 0f, 1.4f, 0.63f, 1.4f, 1.4f)
                verticalLineToRelative(0.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.3f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.4f, -0.4f)
                horizontalLineTo(6.4f)
                arcTo(1.4f, 1.4f, 0f, false, true, 5f, 9.4f)
                verticalLineToRelative(-0.46f)
                arcToRelative(3.65f, 3.65f, 0f, false, true, -1.9f, -1.37f)
                arcTo(5.32f, 5.32f, 0f, false, true, 2f, 4.37f)
                arcTo(3.43f, 3.43f, 0f, false, true, 5.5f, 1f)
                close()
                moveToRelative(0.07f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.14f, 1f)
                curveToRelative(0.3f, 0.04f, 0.53f, 0.27f, 0.58f, 0.57f)
                arcTo(0.5f, 0.5f, 0f, false, false, 7f, 4.43f)
                arcTo(1.68f, 1.68f, 0f, false, false, 5.57f, 3f)
                close()
            }
        }.build()
        return _Balloon12!!
    }

@Suppress("ObjectPropertyName")
private var _Balloon12: ImageVector? = null
