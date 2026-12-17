package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallMissed16: ImageVector
    get() {
        if (_CallMissed16 != null) {
            return _CallMissed16!!
        }
        _CallMissed16 = ImageVector.Builder(
            name = "CallMissed16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.45f, 3.92f)
                lineToRelative(0.3f, 1.51f)
                curveToRelative(0.13f, 0.6f, 0.6f, 1.07f, 1.2f, 1.18f)
                lineToRelative(0.68f, 0.13f)
                arcToRelative(2f, 2f, 0f, false, false, 2.3f, -1.52f)
                lineToRelative(0.08f, -0.3f)
                curveToRelative(0.26f, -1.13f, -0.15f, -2.39f, -1.3f, -2.91f)
                arcToRelative(11.47f, 11.47f, 0f, false, false, -9.4f, 0f)
                curveToRelative(-1.15f, 0.52f, -1.57f, 1.79f, -1.3f, 2.91f)
                lineToRelative(0.06f, 0.3f)
                arcToRelative(2f, 2f, 0f, false, false, 2.3f, 1.52f)
                lineToRelative(0.68f, -0.13f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.2f, -1.18f)
                lineToRelative(0.3f, -1.51f)
                arcToRelative(10.25f, 10.25f, 0f, false, true, 1.46f, -0.17f)
                arcToRelative(7.23f, 7.23f, 0f, false, true, 1.44f, 0.17f)
                close()
                moveTo(7.5f, 9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.28f, 0.23f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(8f, 7f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-3f, 4f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
            }
        }.build()
        return _CallMissed16!!
    }

@Suppress("ObjectPropertyName")
private var _CallMissed16: ImageVector? = null
