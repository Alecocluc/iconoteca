package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentBulletListOff20: ImageVector
    get() {
        if (_DocumentBulletListOff20 != null) {
            return _DocumentBulletListOff20!!
        }
        _DocumentBulletListOff20 = ImageVector.Builder(
            name = "DocumentBulletListOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4.7f)
                lineTo(2.15f, 2.86f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.16f, -1.16f)
                arcTo(1.5f, 1.5f, 0f, false, true, 14.5f, 18f)
                horizontalLineToRelative(-9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 16.5f)
                verticalLineTo(4.7f)
                close()
                moveToRelative(9.3f, 9.3f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.47f, -0.32f)
                lineToRelative(-0.68f, -0.68f)
                close()
                moveToRelative(-1f, -1f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.8f)
                close()
                moveToRelative(-2f, -2f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(-0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.8f)
                close()
                moveToRelative(3.2f, 0f)
                horizontalLineToRelative(-0.38f)
                lineTo(16f, 13.88f)
                verticalLineTo(8f)
                horizontalLineToRelative(-4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10f, 6.5f)
                verticalLineTo(2f)
                horizontalLineTo(5.5f)
                curveToRelative(-0.38f, 0f, -0.73f, 0.14f, -1f, 0.38f)
                lineTo(12.12f, 10f)
                horizontalLineToRelative(1.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveTo(6f, 10.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                close()
                moveToRelative(5f, -8f)
                verticalLineTo(2.25f)
                lineTo(15.75f, 7f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _DocumentBulletListOff20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentBulletListOff20: ImageVector? = null
