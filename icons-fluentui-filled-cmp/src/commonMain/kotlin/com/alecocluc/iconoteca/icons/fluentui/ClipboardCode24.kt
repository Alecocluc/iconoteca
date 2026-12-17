package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardCode24: ImageVector
    get() {
        if (_ClipboardCode24 != null) {
            return _ClipboardCode24!!
        }
        _ClipboardCode24 = ImageVector.Builder(
            name = "ClipboardCode24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 2f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.16f, 0f, 2.11f, 0.87f, 2.24f, 2f)
                horizontalLineToRelative(1.76f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineToRelative(7.46f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -3.43f, -0.45f)
                lineTo(16.06f, 15f)
                horizontalLineToRelative(-0.73f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.89f, -0.41f)
                lineToRelative(-2f, 2.25f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 2.32f)
                lineToRelative(2f, 2.25f)
                curveToRelative(0.35f, 0.39f, 0.82f, 0.59f, 1.3f, 0.59f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0.13f, -1.13f, 1.08f, -2f, 2.24f, -2f)
                close()
                moveToRelative(3.5f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(-2.56f, 15f)
                lineToRelative(2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.12f, -1f)
                lineTo(12.75f, 18f)
                lineToRelative(1.56f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.12f, -1f)
                lineToRelative(-2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(6.34f, -4.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.44f, 0.42f)
                lineToRelative(-2.5f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.44f, -0.42f)
                lineToRelative(2.5f, -8.5f)
                close()
                moveToRelative(2.22f, 7.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.06f, -1.06f)
                lineTo(21.25f, 18f)
                lineToRelative(-1.56f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.12f, -1f)
                lineToRelative(2f, 2.25f)
                curveToRelative(0.25f, 0.29f, 0.25f, 0.71f, 0f, 1f)
                lineToRelative(-2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 0.06f)
                close()
            }
        }.build()
        return _ClipboardCode24!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardCode24: ImageVector? = null
