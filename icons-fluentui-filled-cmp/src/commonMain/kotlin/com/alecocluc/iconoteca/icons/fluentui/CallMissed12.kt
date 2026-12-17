package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallMissed12: ImageVector
    get() {
        if (_CallMissed12 != null) {
            return _CallMissed12!!
        }
        _CallMissed12 = ImageVector.Builder(
            name = "CallMissed12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.95f, 3.02f)
                lineToRelative(0.2f, 1.05f)
                curveToRelative(0.08f, 0.42f, 0.4f, 0.75f, 0.8f, 0.82f)
                lineToRelative(0.44f, 0.09f)
                curveToRelative(0.69f, 0.13f, 1.36f, -0.33f, 1.51f, -1.06f)
                lineToRelative(0.05f, -0.2f)
                curveToRelative(0.17f, -0.78f, -0.1f, -1.66f, -0.85f, -2.02f)
                arcToRelative(7.23f, 7.23f, 0f, false, false, -6.18f, 0f)
                curveToRelative(-0.77f, 0.36f, -1.04f, 1.24f, -0.87f, 2.02f)
                lineToRelative(0.04f, 0.2f)
                curveToRelative(0.16f, 0.73f, 0.83f, 1.19f, 1.52f, 1.06f)
                lineToRelative(0.44f, -0.09f)
                curveToRelative(0.4f, -0.07f, 0.72f, -0.4f, 0.8f, -0.82f)
                lineToRelative(0.2f, -1.05f)
                arcTo(6.5f, 6.5f, 0f, false, true, 6f, 2.91f)
                arcToRelative(4.52f, 4.52f, 0f, false, true, 0.95f, 0.11f)
                close()
                moveTo(6f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(6f, 5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveTo(4f, 8f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
            }
        }.build()
        return _CallMissed12!!
    }

@Suppress("ObjectPropertyName")
private var _CallMissed12: ImageVector? = null
