package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentQuestionMark24: ImageVector
    get() {
        if (_DocumentQuestionMark24 != null) {
            return _DocumentQuestionMark24!!
        }
        _DocumentQuestionMark24 = ImageVector.Builder(
            name = "DocumentQuestionMark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-6.81f)
                arcTo(6.5f, 6.5f, 0f, false, false, 4f, 11.5f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(1.5f, 0.5f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5.5f)
                lineToRelative(-6f, -6f)
                close()
                moveTo(1f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -11f, 0f)
                close()
                moveToRelative(4.75f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                close()
                moveTo(4.5f, 16f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                curveToRelative(0f, 0.73f, -0.21f, 1.14f, -0.75f, 1.7f)
                lineToRelative(-0.27f, 0.28f)
                lineToRelative(-0.11f, 0.12f)
                curveToRelative(-0.29f, 0.32f, -0.37f, 0.53f, -0.37f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                curveToRelative(0f, -0.73f, 0.21f, -1.14f, 0.75f, -1.7f)
                lineToRelative(0.27f, -0.28f)
                lineToRelative(0.11f, -0.12f)
                curveToRelative(0.29f, -0.32f, 0.37f, -0.53f, 0.37f, -0.9f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
            }
        }.build()
        return _DocumentQuestionMark24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentQuestionMark24: ImageVector? = null
