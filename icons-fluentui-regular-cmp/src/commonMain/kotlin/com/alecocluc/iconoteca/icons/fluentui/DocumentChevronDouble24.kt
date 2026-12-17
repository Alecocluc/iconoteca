package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentChevronDouble24: ImageVector
    get() {
        if (_DocumentChevronDouble24 != null) {
            return _DocumentChevronDouble24!!
        }
        _DocumentChevronDouble24 = ImageVector.Builder(
            name = "DocumentChevronDouble24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 20f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-5.73f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, -1.08f, 1.5f)
                horizontalLineTo(18f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9.83f)
                arcToRelative(2f, 2f, 0f, false, false, -0.59f, -1.42f)
                lineTo(13.6f, 2.6f)
                curveToRelative(-0.37f, -0.37f, -0.9f, -0.59f, -1.42f, -0.59f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(7.5f)
                curveToRelative(0.47f, -0.2f, 0.98f, -0.34f, 1.5f, -0.42f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.27f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(10f)
                close()
                moveToRelative(-5f, -15.38f)
                lineToRelative(3.88f, 3.88f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(4.62f)
                close()
                moveTo(6.5f, 23f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, 11f)
                close()
                moveToRelative(-1.15f, -7.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(3.21f, 17.5f)
                lineToRelative(2.14f, -2.15f)
                close()
                moveToRelative(2.3f, -0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2.14f, 2.15f)
                lineToRelative(-2.14f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                close()
            }
        }.build()
        return _DocumentChevronDouble24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentChevronDouble24: ImageVector? = null
