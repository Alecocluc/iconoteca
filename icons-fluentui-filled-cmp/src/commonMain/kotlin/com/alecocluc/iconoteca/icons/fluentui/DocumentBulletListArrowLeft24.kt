package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentBulletListArrowLeft24: ImageVector
    get() {
        if (_DocumentBulletListArrowLeft24 != null) {
            return _DocumentBulletListArrowLeft24!!
        }
        _DocumentBulletListArrowLeft24 = ImageVector.Builder(
            name = "DocumentBulletListArrowLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(7.5f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, 6.03f, 0.54f)
                curveToRelative(0.09f, -0.31f, 0.38f, -0.54f, 0.72f, -0.54f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.06f)
                curveToRelative(0.43f, 0.44f, 0.8f, 0.95f, 1.08f, 1.5f)
                horizontalLineToRelative(3.98f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.42f)
                curveToRelative(0.11f, 0.48f, 0.17f, 0.98f, 0.17f, 1.5f)
                horizontalLineToRelative(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.42f)
                arcToRelative(6.49f, 6.49f, 0f, false, true, -1.64f, 3f)
                horizontalLineTo(18f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(10f)
                horizontalLineToRelative(-6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveToRelative(1.5f, 0f)
                verticalLineTo(2.5f)
                lineToRelative(6f, 6f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(-7f, 15f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, 11f)
                close()
                moveToRelative(3f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4.7f)
                lineToRelative(1.65f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(4.71f, 18f)
                horizontalLineTo(9.5f)
                close()
            }
        }.build()
        return _DocumentBulletListArrowLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentBulletListArrowLeft24: ImageVector? = null
