package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Waves: ImageVector
    get() {
        if (_Waves != null) {
            return _Waves!!
        }
        _Waves = ImageVector.Builder(
            name = "Waves",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveTo(195.58f, 175.16f)
                curveToRelative(-0.72f, 0.36f, -17.89f, 8.84f, -35.58f, 8.84f)
                curveToRelative(-17.89f, 0f, -27.29f, -4.7f, -35.58f, -8.84f)
                curveTo(116.74f, 171.32f, 110.11f, 168f, 96f, 168f)
                curveToRelative(-13.84f, 0f, -28.29f, 7.09f, -28.43f, 7.16f)
                arcToRelative(8f, 8f, 0f, false, true, -7.15f, -14.32f)
                curveTo(61.14f, 160.48f, 78.31f, 152f, 96f, 152f)
                curveToRelative(17.89f, 0f, 27.29f, 4.7f, 35.58f, 8.84f)
                curveToRelative(7.68f, 3.84f, 14.31f, 7.16f, 28.42f, 7.16f)
                curveToRelative(13.84f, 0f, 28.29f, -7.09f, 28.43f, -7.16f)
                arcToRelative(8f, 8f, 0f, false, true, 7.15f, 14.32f)
                close()
                moveToRelative(0f, -40f)
                curveToRelative(-0.72f, 0.36f, -17.89f, 8.84f, -35.58f, 8.84f)
                curveToRelative(-17.89f, 0f, -27.29f, -4.7f, -35.58f, -8.84f)
                curveTo(116.74f, 131.32f, 110.11f, 128f, 96f, 128f)
                curveToRelative(-13.84f, 0f, -28.29f, 7.09f, -28.43f, 7.16f)
                arcToRelative(8f, 8f, 0f, false, true, -7.15f, -14.32f)
                curveTo(61.14f, 120.48f, 78.31f, 112f, 96f, 112f)
                curveToRelative(17.89f, 0f, 27.29f, 4.7f, 35.58f, 8.84f)
                curveToRelative(7.68f, 3.84f, 14.31f, 7.16f, 28.42f, 7.16f)
                curveToRelative(13.84f, 0f, 28.29f, -7.09f, 28.43f, -7.16f)
                arcToRelative(8f, 8f, 0f, false, true, 7.15f, 14.32f)
                close()
                moveToRelative(0f, -40f)
                curveToRelative(-0.72f, 0.36f, -17.89f, 8.84f, -35.58f, 8.84f)
                curveToRelative(-17.89f, 0f, -27.29f, -4.7f, -35.58f, -8.84f)
                curveTo(116.74f, 91.32f, 110.11f, 88f, 96f, 88f)
                curveToRelative(-13.84f, 0f, -28.29f, 7.09f, -28.43f, 7.16f)
                arcToRelative(8f, 8f, 0f, false, true, -7.15f, -14.32f)
                curveTo(61.14f, 80.48f, 78.31f, 72f, 96f, 72f)
                curveToRelative(17.89f, 0f, 27.29f, 4.7f, 35.58f, 8.84f)
                curveTo(139.26f, 84.68f, 145.89f, 88f, 160f, 88f)
                curveToRelative(13.84f, 0f, 28.29f, -7.09f, 28.43f, -7.16f)
                arcToRelative(8f, 8f, 0f, false, true, 7.15f, 14.32f)
                close()
            }
        }.build()
        return _Waves!!
    }

@Suppress("ObjectPropertyName")
private var _Waves: ImageVector? = null
