package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SportSoccer24: ImageVector
    get() {
        if (_SportSoccer24 != null) {
            return _SportSoccer24!!
        }
        _SportSoccer24 = ImageVector.Builder(
            name = "SportSoccer24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveTo(8.24f, 4.37f)
                lineToRelative(3.01f, 1.8f)
                verticalLineToRelative(2.2f)
                lineToRelative(-2.79f, 2.02f)
                lineToRelative(-2.04f, -0.7f)
                lineToRelative(-0.59f, -3.54f)
                arcToRelative(8.53f, 8.53f, 0f, false, true, 2.41f, -1.78f)
                close()
                moveToRelative(-4.62f, 9.07f)
                lineToRelative(2.33f, -2.33f)
                lineToRelative(2.04f, 0.7f)
                lineToRelative(1.08f, 3.34f)
                lineToRelative(-0.97f, 1.58f)
                lineToRelative(-3.3f, -0.2f)
                curveToRelative(-0.58f, -0.92f, -0.99f, -1.97f, -1.18f, -3.1f)
                close()
                moveToRelative(6.91f, 6.93f)
                lineToRelative(-1.18f, -2.8f)
                lineToRelative(0.96f, -1.57f)
                horizontalLineToRelative(3.37f)
                lineToRelative(0.91f, 1.58f)
                lineToRelative(-1.04f, 2.78f)
                arcToRelative(8.55f, 8.55f, 0f, false, true, -3.02f, 0.01f)
                close()
                moveToRelative(8.36f, -3.4f)
                lineToRelative(-3.02f, -0.18f)
                lineToRelative(-0.94f, -1.63f)
                lineToRelative(1.09f, -3.34f)
                lineToRelative(2.01f, -0.7f)
                lineToRelative(2.31f, 2.52f)
                arcToRelative(8.46f, 8.46f, 0f, false, true, -1.45f, 3.34f)
                close()
                moveToRelative(-0.72f, -10.81f)
                lineToRelative(-0.59f, 3.53f)
                lineToRelative(-2.04f, 0.7f)
                lineToRelative(-2.79f, -2.02f)
                verticalLineToRelative(-2.2f)
                lineToRelative(3f, -1.8f)
                arcToRelative(8.53f, 8.53f, 0f, false, true, 2.42f, 1.79f)
                close()
            }
        }.build()
        return _SportSoccer24!!
    }

@Suppress("ObjectPropertyName")
private var _SportSoccer24: ImageVector? = null
