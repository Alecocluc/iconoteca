package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallPark16: ImageVector
    get() {
        if (_CallPark16 != null) {
            return _CallPark16!!
        }
        _CallPark16 = ImageVector.Builder(
            name = "CallPark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(12f, 5f)
                horizontalLineToRelative(-1f)
                verticalLineTo(3f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                close()
                moveTo(4.37f, 2.12f)
                curveToRelative(0.86f, -0.32f, 1.81f, 0.06f, 2.2f, 0.89f)
                lineToRelative(0.57f, 1.19f)
                curveToRelative(0.26f, 0.55f, 0.16f, 1.2f, -0.25f, 1.65f)
                lineTo(5.57f, 7.3f)
                arcToRelative(4.8f, 4.8f, 0f, false, false, 1.35f, 2.29f)
                lineToRelative(1.88f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.46f, 0.42f)
                lineToRelative(0.78f, 0.8f)
                curveToRelative(0.67f, 0.71f, 0.64f, 1.83f, -0.06f, 2.5f)
                lineToRelative(-0.3f, 0.27f)
                curveToRelative(-1.13f, 1.06f, -2.88f, 1.3f, -4.13f, 0.25f)
                arcToRelative(14.36f, 14.36f, 0f, false, true, -2.92f, -3.21f)
                arcToRelative(12.17f, 12.17f, 0f, false, true, -1.59f, -4.55f)
                arcToRelative(3.1f, 3.1f, 0f, false, true, 2.07f, -3.34f)
                lineToRelative(0.26f, -0.1f)
                close()
            }
        }.build()
        return _CallPark16!!
    }

@Suppress("ObjectPropertyName")
private var _CallPark16: ImageVector? = null
