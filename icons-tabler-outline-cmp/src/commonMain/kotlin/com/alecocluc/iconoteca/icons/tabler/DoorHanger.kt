package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Outline.DoorHanger: ImageVector
    get() {
        if (_DoorHanger != null) {
            return _DoorHanger!!
        }
        _DoorHanger = ImageVector.Builder(
            name = "DoorHanger",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 3f)
                arcToRelative(7f, 7f, 0f, false, false, -5.48f, 2.64f)
                arcToRelative(1f, 1f, 0f, false, false, 0.31f, 1.49f)
                lineToRelative(1.76f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.22f, -0.13f)
                arcToRelative(3f, 3f, 0f, false, true, 2.82f, -0.88f)
                arcToRelative(3.09f, 3.09f, 0f, false, true, 2.37f, 3.01f)
                verticalLineToRelative(0.87f)
                lineToRelative(-9.2f, 1.84f)
                arcToRelative(1f, 1f, 0f, false, false, -0.8f, 1f)
                verticalLineToRelative(6.16f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-9.72f)
                arcToRelative(7.18f, 7.18f, 0f, false, false, -7f, -7.28f)
            }
            path(
                stroke = SolidColor(Color(0xFF000000)),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 17f)
                verticalLineToRelative(0.01f)
            }
        }.build()
        return _DoorHanger!!
    }

@Suppress("ObjectPropertyName")
private var _DoorHanger: ImageVector? = null
