package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentQuestionMark16: ImageVector
    get() {
        if (_DocumentQuestionMark16 != null) {
            return _DocumentQuestionMark16!!
        }
        _DocumentQuestionMark16 = ImageVector.Builder(
            name = "DocumentQuestionMark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2.2f)
                curveToRelative(0.32f, -0.08f, 0.66f, -0.15f, 1f, -0.18f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(13f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(9.74f)
                curveToRelative(-0.3f, 0.38f, -0.67f, 0.71f, -1.07f, 1f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5.42f)
                curveToRelative(0f, -0.4f, -0.16f, -0.78f, -0.44f, -1.06f)
                lineToRelative(-2.92f, -2.92f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9.58f, 1f)
                horizontalLineTo(6f)
                close()
                moveToRelative(4f, 3.5f)
                verticalLineTo(2.21f)
                lineToRelative(2.8f, 2.8f)
                horizontalLineToRelative(-2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0f, 6f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 9f, 0f)
                close()
                moveToRelative(-4.5f, 1.88f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, 0f, -1.25f)
                close()
                moveToRelative(0f, -4.88f)
                curveToRelative(1.03f, 0f, 1.85f, 0.85f, 1.85f, 1.95f)
                curveToRelative(0f, 0.59f, -0.21f, 0.91f, -0.72f, 1.32f)
                lineToRelative(-0.28f, 0.22f)
                curveToRelative(-0.25f, 0.19f, -0.33f, 0.3f, -0.35f, 0.44f)
                verticalLineToRelative(0.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, -0.09f)
                curveToRelative(0f, -0.57f, 0.21f, -0.88f, 0.72f, -1.29f)
                lineToRelative(0.27f, -0.21f)
                curveToRelative(0.3f, -0.23f, 0.36f, -0.35f, 0.36f, -0.55f)
                curveToRelative(0f, -0.55f, -0.38f, -0.95f, -0.85f, -0.95f)
                curveToRelative(-0.5f, 0f, -0.86f, 0.37f, -0.85f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                curveToRelative(-0.01f, -1.13f, 0.8f, -1.95f, 1.85f, -1.95f)
                close()
            }
        }.build()
        return _DocumentQuestionMark16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentQuestionMark16: ImageVector? = null
