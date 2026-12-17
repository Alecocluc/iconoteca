package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatHistory24: ImageVector
    get() {
        if (_ChatHistory24 != null) {
            return _ChatHistory24!!
        }
        _ChatHistory24 = ImageVector.Builder(
            name = "ChatHistory24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                arcTo(10f, 10f, 0f, false, false, 5f, 4.86f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(5.52f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 2.35f, 12.93f)
                lineToRelative(-0.27f, -0.15f)
                lineToRelative(-3.99f, 1.11f)
                lineToRelative(1.11f, -3.98f)
                lineToRelative(-0.15f, -0.27f)
                arcToRelative(8.46f, 8.46f, 0f, false, true, -0.84f, -6.1f)
                curveToRelative(0.08f, -0.3f, 0.06f, -0.89f, -0.54f, -1.02f)
                curveToRelative(-0.61f, -0.14f, -0.87f, 0.35f, -0.93f, 0.72f)
                arcToRelative(10.03f, 10.03f, 0f, false, false, 0.85f, 6.85f)
                lineToRelative(-1.06f, 3.83f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.54f, 1.54f)
                lineToRelative(3.82f, -1.07f)
                arcTo(10f, 10f, 0f, false, false, 22f, 12f)
                close()
                moveTo(8.17f, 5.55f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0.18f, 13f)
                lineToRelative(-0.62f, -0.34f)
                lineToRelative(-2.68f, 0.74f)
                lineToRelative(0.75f, -2.67f)
                lineToRelative(-0.35f, -0.63f)
                arcToRelative(7.46f, 7.46f, 0f, false, true, -0.75f, -5.37f)
                arcTo(2.04f, 2.04f, 0f, false, false, 4.6f, 9f)
                horizontalLineToRelative(3.15f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0.42f, -3.45f)
                close()
                moveTo(11.25f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(12f)
                verticalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _ChatHistory24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatHistory24: ImageVector? = null
