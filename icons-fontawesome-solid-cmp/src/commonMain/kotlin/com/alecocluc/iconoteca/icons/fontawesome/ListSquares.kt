package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ListSquares: ImageVector
    get() {
        if (_ListSquares != null) {
            return _ListSquares!!
        }
        _ListSquares = ImageVector.Builder(
            name = "ListSquares",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 48f)
                curveTo(26.7f, 48f, 16f, 58.7f, 16f, 72f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                lineTo(40f, 48f)
                close()
                moveTo(192f, 64f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(288f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(192f, 64f)
                close()
                moveToRelative(0f, 160f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(288f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-288f, 0f)
                close()
                moveToRelative(0f, 160f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(288f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-288f, 0f)
                close()
                moveTo(16f, 232f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                lineToRelative(-48f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                close()
                moveTo(40f, 368f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                lineToRelative(-48f, 0f)
                close()
            }
        }.build()
        return _ListSquares!!
    }

@Suppress("ObjectPropertyName")
private var _ListSquares: ImageVector? = null
