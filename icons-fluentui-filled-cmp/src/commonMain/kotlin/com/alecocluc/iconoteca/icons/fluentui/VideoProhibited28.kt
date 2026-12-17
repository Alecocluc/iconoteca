package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoProhibited28: ImageVector
    get() {
        if (_VideoProhibited28 != null) {
            return _VideoProhibited28!!
        }
        _VideoProhibited28 = ImageVector.Builder(
            name = "VideoProhibited28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 13f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0f, 13f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 0f, -13f)
                close()
                moveTo(4.53f, 23.53f)
                arcToRelative(5f, 5f, 0f, false, false, 7f, -7f)
                lineToRelative(-7f, 7f)
                close()
                moveTo(7.5f, 14.5f)
                arcToRelative(5f, 5f, 0f, false, false, -4.03f, 7.97f)
                lineToRelative(7f, -7f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, -2.97f, -0.97f)
                close()
                moveTo(14.25f, 6f)
                arcTo(3.75f, 3.75f, 0f, false, true, 18f, 9.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 1.96f, -1.5f, 3.57f, -3.42f, 3.73f)
                arcTo(7.49f, 7.49f, 0f, false, false, 2f, 14.4f)
                verticalLineTo(9.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 6f)
                horizontalLineToRelative(8.5f)
                close()
                moveToRelative(9f, 1.31f)
                curveToRelative(1.16f, -0.8f, 2.75f, 0.03f, 2.75f, 1.44f)
                verticalLineToRelative(10.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.75f, 1.43f)
                lineTo(19f, 17.75f)
                verticalLineToRelative(-7.5f)
                lineToRelative(4.25f, -2.94f)
                close()
            }
        }.build()
        return _VideoProhibited28!!
    }

@Suppress("ObjectPropertyName")
private var _VideoProhibited28: ImageVector? = null
