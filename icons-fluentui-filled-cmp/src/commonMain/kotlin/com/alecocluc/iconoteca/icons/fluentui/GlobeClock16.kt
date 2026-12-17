package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GlobeClock16: ImageVector
    get() {
        if (_GlobeClock16 != null) {
            return _GlobeClock16!!
        }
        _GlobeClock16 = ImageVector.Builder(
            name = "GlobeClock16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 13.66f)
                arcTo(5.47f, 5.47f, 0f, false, true, 5.02f, 11f)
                horizontalLineTo(2.8f)
                arcTo(6.02f, 6.02f, 0f, false, false, 6f, 13.66f)
                close()
                moveTo(2.34f, 10f)
                horizontalLineToRelative(2.68f)
                lineToRelative(0.05f, -0.4f)
                arcTo(17.08f, 17.08f, 0f, false, true, 5.12f, 6f)
                horizontalLineTo(2.34f)
                arcToRelative(5.99f, 5.99f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(3.67f, -2.68f)
                curveToRelative(0.37f, -0.51f, 0.81f, -0.96f, 1.33f, -1.32f)
                horizontalLineTo(6.12f)
                curveToRelative(-0.05f, 0.42f, -0.09f, 0.86f, -0.1f, 1.32f)
                close()
                moveToRelative(3.3f, -3.74f)
                curveToRelative(0.15f, 0.42f, 0.29f, 0.9f, 0.4f, 1.42f)
                horizontalLineTo(6.29f)
                curveToRelative(0.11f, -0.53f, 0.25f, -1f, 0.4f, -1.42f)
                curveToRelative(0.22f, -0.55f, 0.46f, -0.97f, 0.7f, -1.23f)
                curveToRelative(0.25f, -0.27f, 0.45f, -0.35f, 0.61f, -0.35f)
                curveToRelative(0.16f, 0f, 0.36f, 0.08f, 0.6f, 0.35f)
                curveToRelative(0.25f, 0.26f, 0.49f, 0.68f, 0.7f, 1.23f)
                close()
                moveTo(10.72f, 5f)
                horizontalLineToRelative(2.47f)
                arcToRelative(6.02f, 6.02f, 0f, false, false, -3.42f, -2.73f)
                curveToRelative(0.17f, 0.28f, 0.32f, 0.6f, 0.45f, 0.95f)
                curveToRelative(0.2f, 0.53f, 0.37f, 1.12f, 0.5f, 1.78f)
                close()
                moveTo(2.8f, 5f)
                horizontalLineToRelative(2.47f)
                curveToRelative(0.13f, -0.66f, 0.3f, -1.25f, 0.5f, -1.78f)
                curveToRelative(0.13f, -0.34f, 0.28f, -0.67f, 0.45f, -0.95f)
                arcTo(6.02f, 6.02f, 0f, false, false, 2.8f, 5f)
                close()
                moveTo(15f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(10.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _GlobeClock16!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeClock16: ImageVector? = null
