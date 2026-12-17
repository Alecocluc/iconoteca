package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.WhereToVote: ImageVector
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
                curveToRelative(3.86f, 0f, 7f, 3.14f, 7f, 7f)
                curveToRelative(0f, 5.25f, -7f, 13f, -7f, 13f)
                reflectiveCurveTo(5f, 14.25f, 5f, 9f)
                curveToRelative(0f, -3.86f, 3.14f, -7f, 7f, -7f)
                close()
                moveToRelative(-1.53f, 12f)
                lineTo(17f, 7.41f)
                lineTo(15.6f, 6f)
                lineToRelative(-5.13f, 5.18f)
                lineTo(8.4f, 9.09f)
                lineTo(7f, 10.5f)
                lineToRelative(3.47f, 3.5f)
                close()
            }
        }.build()
        return _WhereToVote!!
    }

@Suppress("ObjectPropertyName")
private var _WhereToVote: ImageVector? = null
