package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader524: ImageVector
    get() {
        if (_TextHeader524 != null) {
            return _TextHeader524!!
        }
        _TextHeader524 = ImageVector.Builder(
            name = "TextHeader524",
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
                moveToRelative(9.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.57f)
                lineToRelative(-0.35f, 3.49f)
                lineToRelative(0.67f, -0.01f)
                curveToRelative(0.77f, 0f, 1.73f, 0f, 2.16f, 0.07f)
                lineToRelative(0.24f, 0.04f)
                arcToRelative(4.75f, 4.75f, 0f, true, true, -5.36f, 6.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.4f, -0.52f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 3.68f, -4.31f)
                lineToRelative(-0.17f, -0.03f)
                arcToRelative(20.6f, 20.6f, 0f, false, false, -1.95f, -0.05f)
                lineToRelative(-1.04f, 0.01f)
                horizontalLineToRelative(-0.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.77f, -0.82f)
                lineToRelative(0.5f, -5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 15f, 5f)
                horizontalLineToRelative(5.25f)
                close()
            }
        }.build()
        return _TextHeader524!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader524: ImageVector? = null
