package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentBulletListArrowLeft20: ImageVector
    get() {
        if (_DocumentBulletListArrowLeft20 != null) {
            return _DocumentBulletListArrowLeft20!!
        }
        _DocumentBulletListArrowLeft20 = ImageVector.Builder(
            name = "DocumentBulletListArrowLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6.5f)
                verticalLineTo(2f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(5.7f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 4.66f, 0.8f)
                horizontalLineToRelative(4.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(9.74f)
                curveToRelative(0.26f, 0.3f, 0.48f, 0.64f, 0.66f, 1f)
                horizontalLineToRelative(3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2.7f)
                curveToRelative(0.08f, 0.32f, 0.15f, 0.66f, 0.18f, 1f)
                horizontalLineToRelative(2.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2.52f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -1.24f, 3f)
                horizontalLineToRelative(4.76f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10f, 6.5f)
                close()
                moveToRelative(1f, 0f)
                verticalLineTo(2.25f)
                lineTo(15.75f, 7f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(5.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
                moveToRelative(-2.35f, -4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, 0.35f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(4.71f, 15f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4.7f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                close()
            }
        }.build()
        return _DocumentBulletListArrowLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentBulletListArrowLeft20: ImageVector? = null
