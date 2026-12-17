package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader424: ImageVector
    get() {
        if (_TextHeader424 != null) {
            return _TextHeader424!!
        }
        _TextHeader424 = ImageVector.Builder(
            name = "TextHeader424",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(12.5f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(10f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(8.55f, 0.3f)
                arcTo(1f, 1f, 0f, false, true, 21f, 6f)
                verticalLineToRelative(8.5f)
                horizontalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(21f)
                verticalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(16f)
                horizontalLineToRelative(-5.34f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.02f, -1.97f)
                lineToRelative(6.05f, -8.6f)
                lineToRelative(0.11f, -0.14f)
                close()
                moveToRelative(-4.66f, 9.2f)
                horizontalLineToRelative(4.86f)
                verticalLineTo(7.58f)
                lineToRelative(-4.86f, 6.92f)
                close()
            }
        }.build()
        return _TextHeader424!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader424: ImageVector? = null
