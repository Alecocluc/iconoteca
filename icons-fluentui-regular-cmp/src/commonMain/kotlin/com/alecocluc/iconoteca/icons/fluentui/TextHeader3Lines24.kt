package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader3Lines24: ImageVector
    get() {
        if (_TextHeader3Lines24 != null) {
            return _TextHeader3Lines24!!
        }
        _TextHeader3Lines24 = ImageVector.Builder(
            name = "TextHeader3Lines24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(-4f)
                verticalLineTo(2.75f)
                close()
                moveToRelative(-1.5f, 17f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(2.75f, 14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
                moveTo(14.59f, 3.58f)
                curveToRelative(-0.69f, -0.2f, -1.72f, 0.01f, -2.3f, 0.61f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.08f, -1.03f)
                arcTo(3.96f, 3.96f, 0f, false, true, 15f, 2.14f)
                curveToRelative(0.82f, 0.25f, 1.47f, 0.8f, 1.79f, 1.52f)
                curveToRelative(0.32f, 0.74f, 0.27f, 1.6f, -0.26f, 2.35f)
                curveToRelative(-0.14f, 0.19f, -0.29f, 0.35f, -0.45f, 0.5f)
                curveToRelative(0.16f, 0.13f, 0.31f, 0.3f, 0.45f, 0.49f)
                curveToRelative(0.53f, 0.74f, 0.58f, 1.6f, 0.26f, 2.34f)
                arcToRelative(2.8f, 2.8f, 0f, false, true, -1.78f, 1.52f)
                curveToRelative(-1.2f, 0.36f, -2.83f, 0.02f, -3.81f, -1.02f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.08f, -1.03f)
                curveToRelative(0.58f, 0.6f, 1.61f, 0.82f, 2.3f, 0.62f)
                curveToRelative(0.42f, -0.13f, 0.71f, -0.4f, 0.83f, -0.7f)
                arcToRelative(0.85f, 0.85f, 0f, false, false, -0.1f, -0.86f)
                curveToRelative(-0.4f, -0.55f, -1.06f, -0.61f, -1.84f, -0.62f)
                horizontalLineToRelative(-0.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.12f)
                curveToRelative(0.78f, 0f, 1.45f, -0.06f, 1.84f, -0.61f)
                curveToRelative(0.21f, -0.3f, 0.22f, -0.6f, 0.1f, -0.87f)
                arcToRelative(1.3f, 1.3f, 0f, false, false, -0.83f, -0.7f)
                close()
            }
        }.build()
        return _TextHeader3Lines24!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader3Lines24: ImageVector? = null
