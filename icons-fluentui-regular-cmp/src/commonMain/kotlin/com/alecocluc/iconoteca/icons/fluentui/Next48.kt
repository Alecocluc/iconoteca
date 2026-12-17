package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Next48: ImageVector
    get() {
        if (_Next48 != null) {
            return _Next48!!
        }
        _Next48 = ImageVector.Builder(
            name = "Next48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(39.5f, 7.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineToRelative(33.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(7.25f)
                close()
                moveTo(6f, 9.25f)
                verticalLineToRelative(29.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 5.09f, 2.67f)
                lineToRelative(21.5f, -14.74f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -5.36f)
                lineTo(11.1f, 6.58f)
                arcTo(3.25f, 3.25f, 0f, false, false, 6f, 9.26f)
                close()
                moveToRelative(3.67f, -0.61f)
                lineToRelative(21.5f, 14.74f)
                curveToRelative(0.44f, 0.3f, 0.44f, 0.94f, 0f, 1.24f)
                lineTo(9.68f, 39.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.17f, -0.62f)
                verticalLineTo(9.26f)
                curveToRelative(0f, -0.6f, 0.68f, -0.96f, 1.17f, -0.62f)
                close()
            }
        }.build()
        return _Next48!!
    }

@Suppress("ObjectPropertyName")
private var _Next48: ImageVector? = null
