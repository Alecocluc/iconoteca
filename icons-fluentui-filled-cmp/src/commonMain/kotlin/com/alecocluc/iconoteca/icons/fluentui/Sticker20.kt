package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Sticker20: ImageVector
    get() {
        if (_Sticker20 != null) {
            return _Sticker20!!
        }
        _Sticker20 = ImageVector.Builder(
            name = "Sticker20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-3.08f)
                arcToRelative(5.87f, 5.87f, 0f, false, true, -3.47f, -0.47f)
                arcToRelative(4.2f, 4.2f, 0f, false, true, -0.86f, -0.57f)
                lineToRelative(-0.01f, -0.02f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.72f)
                arcToRelative(1f, 1f, 0f, false, false, 0.14f, 0.12f)
                curveToRelative(0.1f, 0.07f, 0.26f, 0.18f, 0.48f, 0.3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 10f, 13f)
                curveToRelative(0.43f, 0f, 0.81f, -0.05f, 1.15f, -0.14f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.6f, -1.86f)
                horizontalLineTo(17f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(1.5f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(6f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-0.7f, 8.41f)
                arcToRelative(2f, 2f, 0f, false, true, -0.8f, 0.5f)
                verticalLineToRelative(-3.16f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(3.15f)
                arcToRelative(2f, 2f, 0f, false, true, -0.49f, 0.8f)
                lineTo(12.8f, 16.4f)
                close()
            }
        }.build()
        return _Sticker20!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker20: ImageVector? = null
