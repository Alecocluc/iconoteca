package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallInbound16: ImageVector
    get() {
        if (_CallInbound16 != null) {
            return _CallInbound16!!
        }
        _CallInbound16 = ImageVector.Builder(
            name = "CallInbound16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.85f, 2.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(10.71f, 6f)
                horizontalLineToRelative(1.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineToRelative(1.8f)
                lineToRelative(3.15f, -3.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveToRelative(-9.48f, -0.03f)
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
                moveToRelative(0f, 0f)
                lineToRelative(0.18f, 0.47f)
                close()
            }
        }.build()
        return _CallInbound16!!
    }

@Suppress("ObjectPropertyName")
private var _CallInbound16: ImageVector? = null
