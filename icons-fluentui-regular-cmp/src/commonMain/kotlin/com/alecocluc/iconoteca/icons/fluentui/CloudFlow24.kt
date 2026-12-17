package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudFlow24: ImageVector
    get() {
        if (_CloudFlow24 != null) {
            return _CloudFlow24!!
        }
        _CloudFlow24 = ImageVector.Builder(
            name = "CloudFlow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 7.79f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                curveToRelative(0.01f, 0.4f, 0.34f, 0.71f, 0.74f, 0.71f)
                horizontalLineToRelative(0.26f)
                arcToRelative(3f, 3f, 0f, false, true, 2.99f, 2.7f)
                curveToRelative(0.56f, 0.2f, 1.06f, 0.53f, 1.46f, 0.95f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.03f, -5.13f)
                arcToRelative(6f, 6f, 0f, false, false, -11.84f, 0f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 16f)
                horizontalLineToRelative(6.68f)
                lineToRelative(0.13f, -0.5f)
                arcToRelative(3f, 3f, 0f, false, true, 0.47f, -1f)
                horizontalLineTo(6.5f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                horizontalLineToRelative(0.26f)
                curveToRelative(0.4f, 0f, 0.73f, -0.31f, 0.75f, -0.71f)
                close()
                moveToRelative(11.75f, 5.71f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(-3.03f, 2.25f)
                horizontalLineToRelative(0.47f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -0.14f, -1.5f)
                horizontalLineToRelative(-0.33f)
                arcToRelative(2f, 2f, 0f, false, false, -1.94f, 1.5f)
                lineToRelative(-1.01f, 3.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.49f, 0.37f)
                horizontalLineToRelative(-0.8f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -0.28f, 1.5f)
                horizontalLineToRelative(1.08f)
                arcToRelative(2f, 2f, 0f, false, false, 1.94f, -1.5f)
                lineToRelative(1.01f, -3.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.49f, -0.37f)
                close()
                moveTo(8f, 20.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                close()
            }
        }.build()
        return _CloudFlow24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudFlow24: ImageVector? = null
