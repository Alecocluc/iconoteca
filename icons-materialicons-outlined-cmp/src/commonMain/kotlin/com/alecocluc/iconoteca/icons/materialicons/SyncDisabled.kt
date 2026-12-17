package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SyncDisabled: ImageVector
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
                curveToRelative(-0.66f, 0.17f, -1.29f, 0.43f, -1.88f, 0.75f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.13f, -0.05f, 0.25f, -0.11f, 0.38f, -0.16f)
                close()
                moveTo(20f, 12f)
                curveToRelative(0f, -2.21f, -0.91f, -4.2f, -2.36f, -5.64f)
                lineTo(20f, 4f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                lineToRelative(2.24f, -2.24f)
                arcTo(6.003f, 6.003f, 0f, false, true, 18f, 12f)
                curveToRelative(0f, 0.85f, -0.19f, 1.65f, -0.51f, 2.38f)
                lineToRelative(1.5f, 1.5f)
                arcTo(7.921f, 7.921f, 0f, false, false, 20f, 12f)
                close()
                moveTo(4.27f, 4f)
                lineTo(2.86f, 5.41f)
                lineToRelative(2.36f, 2.36f)
                arcToRelative(7.925f, 7.925f, 0f, false, false, 1.14f, 9.87f)
                lineTo(4f, 20f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                lineToRelative(-2.24f, 2.24f)
                arcTo(6.003f, 6.003f, 0f, false, true, 6f, 12f)
                curveToRelative(0f, -1f, 0.25f, -1.94f, 0.68f, -2.77f)
                lineToRelative(8.08f, 8.08f)
                curveToRelative(-0.25f, 0.13f, -0.5f, 0.24f, -0.76f, 0.34f)
                verticalLineToRelative(2.09f)
                curveToRelative(0.8f, -0.21f, 1.55f, -0.54f, 2.23f, -0.96f)
                lineToRelative(2.58f, 2.58f)
                lineToRelative(1.41f, -1.41f)
                lineTo(4.27f, 4f)
                close()
            }
        }.build()
        return _SyncDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _SyncDisabled: ImageVector? = null
