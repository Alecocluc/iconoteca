package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Gitlfs: ImageVector
    get() {
        if (_Gitlfs != null) {
            return _Gitlfs!!
        }
        _Gitlfs = ImageVector.Builder(
            name = "Gitlfs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.967f, 0.304f)
                lineTo(0f, 7.215f)
                verticalLineToRelative(9.68f)
                lineToRelative(11.79f, 6.802f)
                verticalLineTo(14.02f)
                lineToRelative(11.96f, -6.91f)
                lineToRelative(-4.383f, -2.53f)
                lineToRelative(-11.959f, 6.905f)
                verticalLineToRelative(3.887f)
                lineToRelative(-2.775f, -1.601f)
                verticalLineTo(9.886f)
                lineToRelative(11.965f, -6.91f)
                close()
                moveTo(24f, 7.545f)
                lineTo(12.29f, 14.31f)
                verticalLineToRelative(9.387f)
                lineTo(24f, 16.929f)
                verticalLineTo(7.547f)
                close()
            }
        }.build()
        return _Gitlfs!!
    }

@Suppress("ObjectPropertyName")
private var _Gitlfs: ImageVector? = null
