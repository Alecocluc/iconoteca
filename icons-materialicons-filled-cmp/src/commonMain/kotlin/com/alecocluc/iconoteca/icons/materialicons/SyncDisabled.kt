package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.SyncDisabled: ImageVector
    get() {
        if (_SyncDisabled != null) {
            return _SyncDisabled!!
        }
        _SyncDisabled = ImageVector.Builder(
            name = "SyncDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6.35f)
                verticalLineTo(4.26f)
                curveToRelative(-0.8f, 0.21f, -1.55f, 0.54f, -2.23f, 0.96f)
                lineToRelative(1.46f, 1.46f)
                curveToRelative(0.25f, -0.12f, 0.5f, -0.24f, 0.77f, -0.33f)
                close()
                moveToRelative(-7.14f, -0.94f)
                lineToRelative(2.36f, 2.36f)
                arcToRelative(7.925f, 7.925f, 0f, false, false, 1.14f, 9.87f)
                lineTo(4f, 20f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                lineToRelative(-2.24f, 2.24f)
                arcTo(6.003f, 6.003f, 0f, false, true, 6f, 12f)
                curveToRelative(0f, -1f, 0.25f, -1.94f, 0.68f, -2.77f)
                lineToRelative(8.08f, 8.08f)
                curveToRelative(-0.25f, 0.13f, -0.5f, 0.25f, -0.77f, 0.34f)
                verticalLineToRelative(2.09f)
                curveToRelative(0.8f, -0.21f, 1.55f, -0.54f, 2.23f, -0.96f)
                lineToRelative(2.36f, 2.36f)
                lineToRelative(1.27f, -1.27f)
                lineTo(4.14f, 4.14f)
                lineTo(2.86f, 5.41f)
                close()
                moveTo(20f, 4f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                lineToRelative(2.24f, -2.24f)
                arcTo(6.003f, 6.003f, 0f, false, true, 18f, 12f)
                curveToRelative(0f, 1f, -0.25f, 1.94f, -0.68f, 2.77f)
                lineToRelative(1.46f, 1.46f)
                arcToRelative(7.925f, 7.925f, 0f, false, false, -1.14f, -9.87f)
                lineTo(20f, 4f)
                close()
            }
        }.build()
        return _SyncDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _SyncDisabled: ImageVector? = null
