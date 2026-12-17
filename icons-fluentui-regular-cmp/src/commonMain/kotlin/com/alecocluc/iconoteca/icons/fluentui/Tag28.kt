package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Tag28: ImageVector
    get() {
        if (_Tag28 != null) {
            return _Tag28!!
        }
        _Tag28 = ImageVector.Builder(
            name = "Tag28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.5f, 10f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(-4.21f, -7f)
                curveToRelative(-0.87f, 0f, -1.7f, 0.34f, -2.3f, 0.95f)
                lineTo(3.74f, 13.2f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 4.6f)
                lineToRelative(6.46f, 6.46f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 4.6f, 0f)
                lineToRelative(9.25f, -9.25f)
                curveToRelative(0.6f, -0.6f, 0.95f, -1.43f, 0.95f, -2.3f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22.25f, 3f)
                horizontalLineToRelative(-6.96f)
                close()
                moveToRelative(-1.24f, 2.01f)
                curveToRelative(0.33f, -0.33f, 0.77f, -0.51f, 1.24f, -0.51f)
                horizontalLineToRelative(6.96f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(6.96f)
                curveToRelative(0f, 0.47f, -0.18f, 0.91f, -0.51f, 1.24f)
                lineToRelative(-9.25f, 9.25f)
                curveToRelative(-0.69f, 0.69f, -1.8f, 0.69f, -2.48f, 0f)
                lineTo(4.8f, 16.74f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -2.48f)
                lineToRelative(9.25f, -9.25f)
                close()
            }
        }.build()
        return _Tag28!!
    }

@Suppress("ObjectPropertyName")
private var _Tag28: ImageVector? = null
