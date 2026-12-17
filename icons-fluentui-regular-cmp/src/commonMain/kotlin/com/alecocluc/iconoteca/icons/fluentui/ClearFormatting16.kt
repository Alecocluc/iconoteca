package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClearFormatting16: ImageVector
    get() {
        if (_ClearFormatting16 != null) {
            return _ClearFormatting16!!
        }
        _ClearFormatting16 = ImageVector.Builder(
            name = "ClearFormatting16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.49f, 0.38f)
                lineToRelative(-0.25f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.98f, 0.24f)
                lineTo(3.14f, 3f)
                horizontalLineToRelative(2.72f)
                lineToRelative(-1.4f, 8f)
                horizontalLineToRelative(-0.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.3f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(-0.55f)
                lineToRelative(1.4f, -8f)
                horizontalLineToRelative(2.98f)
                lineToRelative(-0.1f, 0.38f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.98f, 0.24f)
                lineToRelative(0.25f, -1f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10.5f, 2f)
                horizontalLineTo(2.75f)
                close()
                moveTo(1.5f, 13f)
                horizontalLineToRelative(4.7f)
                curveToRelative(0.1f, 0.35f, 0.24f, 0.68f, 0.4f, 1f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveTo(16f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.65f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.15f, 1.14f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.14f, 1.15f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.15f, -1.14f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.14f, -1.15f)
                lineToRelative(1.14f, -1.15f)
                close()
            }
        }.build()
        return _ClearFormatting16!!
    }

@Suppress("ObjectPropertyName")
private var _ClearFormatting16: ImageVector? = null
