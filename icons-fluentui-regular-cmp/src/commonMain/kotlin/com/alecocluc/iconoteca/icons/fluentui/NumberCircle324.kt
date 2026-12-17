package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle324: ImageVector
    get() {
        if (_NumberCircle324 != null) {
            return _NumberCircle324!!
        }
        _NumberCircle324 = ImageVector.Builder(
            name = "NumberCircle324",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 0f, 17f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                close()
                moveTo(2f, 12f)
                arcToRelative(10f, 10f, 0f, true, true, 20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, -20f, 0f)
                close()
                moveToRelative(8.5f, 0f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(0.87f)
                curveToRelative(1.11f, 0f, 1.88f, -0.8f, 1.88f, -1.63f)
                curveTo(14f, 8.8f, 13.23f, 8f, 12.12f, 8f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -1.93f, 0.8f)
                arcToRelative(2.15f, 2.15f, 0f, false, false, -0.11f, 0.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.16f, -0.96f)
                lineToRelative(0.01f, -0.01f)
                lineToRelative(0.02f, -0.02f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.21f, -0.22f)
                arcToRelative(4.24f, 4.24f, 0f, false, true, 2.96f, -1.2f)
                curveToRelative(1.8f, -0.01f, 3.38f, 1.32f, 3.38f, 3.12f)
                arcTo(3f, 3f, 0f, false, true, 14.32f, 12f)
                arcToRelative(3f, 3f, 0f, false, true, 1.18f, 2.38f)
                curveToRelative(0f, 1.79f, -1.58f, 3.12f, -3.38f, 3.12f)
                arcToRelative(4.24f, 4.24f, 0f, false, true, -3.17f, -1.43f)
                lineToRelative(-0.02f, -0.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.14f, -0.97f)
                lineToRelative(0.03f, 0.02f)
                lineToRelative(0.1f, 0.1f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 1.93f, 0.8f)
                curveToRelative(1.1f, 0f, 1.87f, -0.8f, 1.87f, -1.63f)
                curveToRelative(0f, -0.82f, -0.77f, -1.62f, -1.88f, -1.62f)
                horizontalLineToRelative(-0.87f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(-0.43f, 3.08f)
                close()
            }
        }.build()
        return _NumberCircle324!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle324: ImageVector? = null
