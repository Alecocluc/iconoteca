package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wikidata: ImageVector
    get() {
        if (_Wikidata != null) {
            return _Wikidata!!
        }
        _Wikidata = ImageVector.Builder(
            name = "Wikidata",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 4.583f)
                verticalLineToRelative(14.833f)
                horizontalLineToRelative(0.865f)
                verticalLineTo(4.583f)
                close()
                moveToRelative(1.788f, 0f)
                verticalLineToRelative(14.833f)
                horizontalLineToRelative(2.653f)
                verticalLineTo(4.583f)
                close()
                moveToRelative(3.518f, 0f)
                verticalLineToRelative(14.832f)
                horizontalLineTo(7.96f)
                verticalLineTo(4.583f)
                close()
                moveToRelative(3.547f, 0f)
                verticalLineToRelative(14.834f)
                horizontalLineToRelative(0.866f)
                verticalLineTo(4.583f)
                close()
                moveToRelative(1.789f, 0f)
                verticalLineToRelative(14.833f)
                horizontalLineToRelative(0.865f)
                verticalLineTo(4.583f)
                close()
                moveToRelative(1.759f, 0f)
                verticalLineToRelative(14.834f)
                horizontalLineToRelative(2.653f)
                verticalLineTo(4.583f)
                close()
                moveToRelative(3.518f, 0f)
                verticalLineToRelative(14.834f)
                horizontalLineToRelative(0.923f)
                verticalLineTo(4.583f)
                close()
                moveToRelative(1.788f, 0f)
                verticalLineToRelative(14.833f)
                horizontalLineToRelative(2.653f)
                verticalLineTo(4.583f)
                close()
                moveToRelative(3.64f, 0f)
                verticalLineToRelative(14.834f)
                horizontalLineToRelative(0.865f)
                verticalLineTo(4.583f)
                close()
                moveToRelative(1.788f, 0f)
                verticalLineToRelative(14.834f)
                horizontalLineTo(24f)
                verticalLineTo(4.583f)
                close()
            }
        }.build()
        return _Wikidata!!
    }

@Suppress("ObjectPropertyName")
private var _Wikidata: ImageVector? = null
