package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mold20: ImageVector
    get() {
        if (_Mold20 != null) {
            return _Mold20!!
        }
        _Mold20 = ImageVector.Builder(
            name = "Mold20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.51f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, 2f, 0.78f)
                lineToRelative(1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(16.21f, 4.5f)
                curveToRelative(0.46f, 0.6f, 0.72f, 1.3f, 0.78f, 2.01f)
                horizontalLineToRelative(1.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1.56f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, -1.06f, 2f)
                lineToRelative(-1.33f, 1.34f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.71f)
                lineToRelative(-1.31f, -1.3f)
                lineToRelative(-2.3f, 2.29f)
                lineToRelative(1.31f, 1.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.71f)
                lineToRelative(-1.31f, -1.3f)
                lineToRelative(-1.34f, 1.33f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, -2f, 1.06f)
                verticalLineToRelative(1.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1.51f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, -2f, -0.78f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.71f)
                lineToRelative(1.64f, -1.64f)
                arcTo(3.8f, 3.8f, 0f, false, true, 3f, 13.5f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.56f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, 1.06f, -2f)
                lineToRelative(1.33f, -1.34f)
                lineToRelative(-1.3f, -1.3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.71f)
                lineToRelative(1.31f, 1.3f)
                lineToRelative(2.3f, -2.29f)
                lineToRelative(-1.31f, -1.3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.71f)
                lineToRelative(1.31f, 1.3f)
                lineToRelative(1.34f, -1.33f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, 2f, -1.06f)
                verticalLineTo(1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(6.75f, 14f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(14f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
            }
        }.build()
        return _Mold20!!
    }

@Suppress("ObjectPropertyName")
private var _Mold20: ImageVector? = null
