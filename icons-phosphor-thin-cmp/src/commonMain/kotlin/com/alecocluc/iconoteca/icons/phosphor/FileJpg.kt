package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FileJpg: ImageVector
    get() {
        if (_FileJpg != null) {
            return _FileJpg!!
        }
        _FileJpg = ImageVector.Builder(
            name = "FileJpg",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 148f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(196f)
                horizontalLineToRelative(12f)
                arcToRelative(24f, 24f, 0f, false, false, 0f, -48f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(108f)
                verticalLineTo(156f)
                horizontalLineToRelative(12f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 32f)
                close()
                moveToRelative(92f, -4f)
                verticalLineToRelative(16.87f)
                arcToRelative(4f, 4f, 0f, false, true, -1.11f, 2.77f)
                arcTo(26.11f, 26.11f, 0f, false, true, 192f, 212f)
                curveToRelative(-15.44f, 0f, -28f, -14.36f, -28f, -32f)
                reflectiveCurveToRelative(12.56f, -32f, 28f, -32f)
                arcToRelative(25.41f, 25.41f, 0f, false, true, 14.24f, 4.43f)
                arcToRelative(4f, 4f, 0f, true, true, -4.48f, 6.63f)
                arcTo(17.45f, 17.45f, 0f, false, false, 192f, 156f)
                curveToRelative(-11f, 0f, -20f, 10.77f, -20f, 24f)
                reflectiveCurveToRelative(9f, 24f, 20f, 24f)
                arcToRelative(17.87f, 17.87f, 0f, false, false, 12f, -4.82f)
                verticalLineTo(188f)
                horizontalLineToRelative(-4f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(8f)
                arcTo(4f, 4f, 0f, false, true, 212f, 184f)
                close()
                moveTo(76f, 152f)
                verticalLineToRelative(38f)
                arcToRelative(22f, 22f, 0f, false, true, -44f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                arcToRelative(14f, 14f, 0f, false, false, 28f, 0f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(210.83f, 85.17f)
                lineToRelative(-56f, -56f)
                arcTo(4f, 4f, 0f, false, false, 152f, 28f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 40f)
                verticalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(92f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(88f)
                arcTo(4f, 4f, 0f, false, false, 210.83f, 85.17f)
                close()
                moveTo(156f, 84f)
                verticalLineTo(41.65f)
                lineTo(198.34f, 84f)
                close()
            }
        }.build()
        return _FileJpg!!
    }

@Suppress("ObjectPropertyName")
private var _FileJpg: ImageVector? = null
