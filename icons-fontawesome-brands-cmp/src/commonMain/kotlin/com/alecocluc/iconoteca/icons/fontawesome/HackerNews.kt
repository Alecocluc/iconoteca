package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.HackerNews: ImageVector
    get() {
        if (_HackerNews != null) {
            return _HackerNews!!
        }
        _HackerNews = ImageVector.Builder(
            name = "HackerNews",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 32f)
                lineToRelative(0f, 448f)
                lineToRelative(448f, 0f)
                lineToRelative(0f, -448f)
                lineToRelative(-448f, 0f)
                close()
                moveTo(21.2f, 229.2f)
                lineToRelative(-0.2f, 0f)
                curveToRelative(0.1f, -0.1f, 0.2f, -0.3f, 0.3f, -0.4f)
                curveToRelative(0f, 0.1f, 0f, 0.3f, -0.1f, 0.4f)
                close()
                moveToRelative(218f, 53.9f)
                lineToRelative(0f, 100.9f)
                lineToRelative(-31.4f, 0f)
                lineToRelative(0f, -102.7f)
                lineToRelative(-79.8f, -153.3f)
                lineToRelative(37.3f, 0f)
                curveToRelative(52.5f, 98.3f, 49.2f, 101.2f, 59.3f, 125.6f)
                curveToRelative(12.3f, -27f, 5.8f, -24.4f, 60.6f, -125.6f)
                lineToRelative(34.8f, 0f)
                lineToRelative(-80.8f, 155.1f)
                close()
            }
        }.build()
        return _HackerNews!!
    }

@Suppress("ObjectPropertyName")
private var _HackerNews: ImageVector? = null
