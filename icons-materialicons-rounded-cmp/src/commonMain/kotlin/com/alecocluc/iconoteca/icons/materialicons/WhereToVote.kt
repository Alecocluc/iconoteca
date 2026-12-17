package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.WhereToVote: ImageVector
    get() {
        if (_WhereToVote != null) {
            return _WhereToVote!!
        }
        _WhereToVote = ImageVector.Builder(
            name = "WhereToVote",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveToRelative(-4.2f, 0f, -8f, 3.22f, -8f, 8.2f)
                curveToRelative(0f, 3.18f, 2.45f, 6.92f, 7.34f, 11.23f)
                curveToRelative(0.38f, 0.33f, 0.95f, 0.33f, 1.33f, 0f)
                curveTo(17.55f, 17.12f, 20f, 13.38f, 20f, 10.2f)
                curveTo(20f, 5.22f, 16.2f, 2f, 12f, 2f)
                close()
                moveToRelative(-1.77f, 10.66f)
                lineToRelative(-1.41f, -1.41f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(0.71f, 0.71f)
                lineToRelative(2.83f, -2.83f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, 1.41f)
                lineToRelative(-3.54f, 3.54f)
                curveToRelative(-0.38f, 0.38f, -1.02f, 0.38f, -1.41f, -0.01f)
                close()
            }
        }.build()
        return _WhereToVote!!
    }

@Suppress("ObjectPropertyName")
private var _WhereToVote: ImageVector? = null
