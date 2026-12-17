package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextBulletListEdit20: ImageVector
    get() {
        if (_TextBulletListEdit20 != null) {
            return _TextBulletListEdit20!!
        }
        _TextBulletListEdit20 = ImageVector.Builder(
            name = "TextBulletListEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.81f, 10.55f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.82f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.03f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                lineToRelative(4.83f, -4.83f)
                close()
                moveTo(3.25f, 13.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(8.02f, 1.17f)
                arcToRelative(3.2f, 3.2f, 0f, false, false, -0.6f, 0.83f)
                horizontalLineTo(7.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(4.2f)
                lineToRelative(-0.68f, 0.67f)
                close()
                moveTo(3.25f, 8.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(14f, 0.5f)
                curveToRelative(0.1f, 0f, 0.2f, 0.02f, 0.3f, 0.06f)
                curveToRelative(-0.53f, 0.11f, -1.04f, 0.37f, -1.45f, 0.78f)
                lineToRelative(-0.66f, 0.66f)
                horizontalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(9.5f)
                close()
                moveToRelative(-14f, -5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(14f, 0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(9.5f)
                close()
            }
        }.build()
        return _TextBulletListEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _TextBulletListEdit20: ImageVector? = null
