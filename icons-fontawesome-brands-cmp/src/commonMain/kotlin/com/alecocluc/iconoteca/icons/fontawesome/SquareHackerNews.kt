package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SquareHackerNews: ImageVector
    get() {
        if (_SquareHackerNews != null) {
            return _SquareHackerNews!!
        }
        _SquareHackerNews = ImageVector.Builder(
            name = "SquareHackerNews",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 96f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                close()
                moveTo(21f, 229.2f)
                reflectiveCurveToRelative(0.1f, -0.1f, 0.1f, -0.2f)
                reflectiveCurveToRelative(0.1f, -0.2f, 0.2f, -0.2f)
                curveToRelative(0f, 0.1f, 0f, 0.3f, -0.1f, 0.4f)
                lineToRelative(-0.2f, 0f)
                close()
                moveTo(239.2f, 384f)
                lineToRelative(-31.4f, 0f)
                lineToRelative(0f, -102.7f)
                lineToRelative(-79.8f, -153.3f)
                lineToRelative(37.3f, 0f)
                curveToRelative(41.5f, 77.7f, 48.1f, 95.8f, 54.1f, 112f)
                curveToRelative(1.6f, 4.3f, 3.1f, 8.5f, 5.2f, 13.6f)
                curveToRelative(3.2f, -7f, 5.1f, -11.9f, 7.1f, -17.3f)
                curveToRelative(5.9f, -15.3f, 12.8f, -33.2f, 53.5f, -108.3f)
                lineToRelative(34.8f, 0f)
                lineToRelative(-80.8f, 155.1f)
                lineToRelative(0f, 100.9f)
                close()
            }
        }.build()
        return _SquareHackerNews!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHackerNews: ImageVector? = null
