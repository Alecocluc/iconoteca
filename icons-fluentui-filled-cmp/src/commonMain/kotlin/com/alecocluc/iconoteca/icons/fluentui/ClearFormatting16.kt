package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClearFormatting16: ImageVector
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
                moveTo(2.96f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.73f, 0.57f)
                lineTo(2f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.46f, 0.37f)
                lineToRelative(0.1f, -0.38f)
                horizontalLineToRelative(2.02f)
                lineToRelative(-1.23f, 7f)
                horizontalLineToRelative(-0.38f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.06f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, 0.07f, -1.5f)
                horizontalLineToRelative(-0.22f)
                lineToRelative(1.22f, -7f)
                horizontalLineToRelative(2.23f)
                verticalLineToRelative(0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.45f, 0.37f)
                lineToRelative(0.24f, -0.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.73f, -0.93f)
                horizontalLineTo(2.96f)
                close()
                moveTo(1.75f, 12.5f)
                horizontalLineToRelative(4.34f)
                curveToRelative(0.1f, 0.53f, 0.27f, 1.03f, 0.51f, 1.5f)
                horizontalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(14.25f, -1f)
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
