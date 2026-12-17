package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentPill24: ImageVector
    get() {
        if (_DocumentPill24 != null) {
            return _DocumentPill24!!
        }
        _DocumentPill24 = ImageVector.Builder(
            name = "DocumentPill24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 4.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(12f)
                verticalLineTo(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(1.43f)
                curveToRelative(0.48f, -0.2f, 0.99f, -0.3f, 1.5f, -0.3f)
                verticalLineTo(9.66f)
                curveToRelative(0f, -0.46f, -0.18f, -0.9f, -0.51f, -1.23f)
                lineTo(13.57f, 2.5f)
                arcTo(1.75f, 1.75f, 0f, false, false, 12.34f, 2f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 2f, 4f, 3f, 4f, 4.25f)
                verticalLineToRelative(15.5f)
                curveTo(4f, 20.99f, 5f, 22f, 6.25f, 22f)
                horizontalLineToRelative(5.43f)
                arcToRelative(3.86f, 3.86f, 0f, false, true, -0.52f, -1.5f)
                horizontalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(4.25f)
                close()
                moveTo(17.44f, 8.5f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(4.56f)
                lineToRelative(3.94f, 3.94f)
                close()
                moveToRelative(4.59f, 4.47f)
                arcToRelative(2.87f, 2.87f, 0f, false, false, -4.06f, 0f)
                lineToRelative(-5f, 5f)
                arcToRelative(2.87f, 2.87f, 0f, true, false, 4.06f, 4.06f)
                lineToRelative(5f, -5f)
                arcToRelative(2.87f, 2.87f, 0f, false, false, 0f, -4.06f)
                close()
                moveToRelative(-3f, 1.06f)
                arcToRelative(1.37f, 1.37f, 0f, true, true, 1.94f, 1.94f)
                lineTo(19f, 17.94f)
                lineTo(17.06f, 16f)
                lineToRelative(1.97f, -1.97f)
                close()
                moveToRelative(-2f, 4.94f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(1f, -1f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _DocumentPill24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentPill24: ImageVector? = null
