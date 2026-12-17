package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MathOperations: ImageVector
    get() {
        if (_MathOperations != null) {
            return _MathOperations!!
        }
        _MathOperations = ImageVector.Builder(
            name = "MathOperations",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(116f, 72f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(64f)
                arcTo(12f, 12f, 0f, false, true, 116f, 72f)
                close()
                moveTo(104f, 172f)
                horizontalLineTo(84f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(20f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(60f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(196f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(48f, 4f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(64f, 16f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-64.49f, -87.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineTo(184f, 89f)
                lineToRelative(15.51f, 15.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineTo(201f, 72f)
                lineToRelative(15.52f, -15.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(184f, 55f)
                lineTo(168.49f, 39.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(167f, 72f)
                lineTo(151.51f, 87.51f)
                arcTo(12f, 12f, 0f, false, false, 151.51f, 104.49f)
                close()
            }
        }.build()
        return _MathOperations!!
    }

@Suppress("ObjectPropertyName")
private var _MathOperations: ImageVector? = null
