package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BaseballBatBall: ImageVector
    get() {
        if (_BaseballBatBall != null) {
            return _BaseballBatBall!!
        }
        _BaseballBatBall = ImageVector.Builder(
            name = "BaseballBatBall",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(464.1f, 544f)
                arcToRelative(80f, 80f, 0f, true, true, 0f, -160f)
                arcToRelative(80f, 80f, 0f, true, true, 0f, 160f)
                close()
                moveToRelative(8.4f, -576f)
                curveToRelative(15.1f, 0f, 29.7f, 5.8f, 40.7f, 16.2f)
                lineToRelative(47.2f, 44.8f)
                curveToRelative(12.6f, 12f, 19.1f, 29f, 17.5f, 46.3f)
                curveToRelative(-1.2f, 13.3f, -7f, 25.8f, -16.5f, 35.2f)
                lineTo(363.1f, 309f)
                curveToRelative(-7.3f, 7.3f, -15.7f, 13.4f, -25f, 18f)
                lineTo(206f, 393f)
                curveToRelative(-9.2f, 4.6f, -17.7f, 10.7f, -25f, 18f)
                lineToRelative(-92f, 92f)
                lineToRelative(1.7f, 1.8f)
                curveToRelative(7.7f, 9.4f, 7.1f, 23.3f, -1.7f, 32.1f)
                reflectiveCurveToRelative(-22.7f, 9.3f, -32.1f, 1.7f)
                lineToRelative(-1.8f, -1.7f)
                lineToRelative(-48f, -48f)
                lineToRelative(-1.7f, -1.8f)
                curveToRelative(-7.7f, -9.4f, -7.1f, -23.3f, 1.7f, -32.1f)
                reflectiveCurveToRelative(22.7f, -9.3f, 32.1f, -1.7f)
                lineToRelative(1.8f, 1.7f)
                lineToRelative(92f, -92f)
                curveToRelative(7.3f, -7.3f, 13.4f, -15.7f, 18f, -25f)
                lineToRelative(66.1f, -132.1f)
                curveToRelative(4.6f, -9.2f, 10.7f, -17.7f, 18f, -25f)
                lineTo(430.8f, -14.7f)
                curveTo(441.9f, -25.8f, 456.9f, -32f, 472.5f, -32f)
                close()
            }
        }.build()
        return _BaseballBatBall!!
    }

@Suppress("ObjectPropertyName")
private var _BaseballBatBall: ImageVector? = null
