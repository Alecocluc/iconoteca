package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentQuestionMark20: ImageVector
    get() {
        if (_DocumentQuestionMark20 != null) {
            return _DocumentQuestionMark20!!
        }
        _DocumentQuestionMark20 = ImageVector.Builder(
            name = "DocumentQuestionMark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(9.74f)
                arcTo(5.5f, 5.5f, 0f, false, false, 4f, 9.2f)
                verticalLineTo(3.5f)
                curveTo(4f, 2.67f, 4.67f, 2f, 5.5f, 2f)
                horizontalLineTo(10f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.25f)
                lineTo(11f, 2.25f)
                close()
                moveTo(10f, 14.5f)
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
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                curveToRelative(-0.01f, -1.13f, 0.8f, -1.95f, 1.85f, -1.95f)
                close()
            }
        }.build()
        return _DocumentQuestionMark20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentQuestionMark20: ImageVector? = null
