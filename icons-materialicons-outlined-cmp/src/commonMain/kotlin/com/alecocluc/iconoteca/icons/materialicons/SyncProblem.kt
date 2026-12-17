package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SyncProblem: ImageVector
    get() {
        if (_SyncProblem != null) {
            return _SyncProblem!!
        }
        _SyncProblem = ImageVector.Builder(
            name = "SyncProblem",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 12f)
                curveToRelative(0f, 2.21f, 0.91f, 4.2f, 2.36f, 5.64f)
                lineTo(3f, 20f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                lineToRelative(-2.24f, 2.24f)
                arcTo(6.003f, 6.003f, 0f, false, true, 5f, 12f)
                arcToRelative(5.99f, 5.99f, 0f, false, true, 4f, -5.65f)
                verticalLineTo(4.26f)
                curveTo(5.55f, 5.15f, 3f, 8.27f, 3f, 12f)
                close()
                moveToRelative(8f, 5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                close()
                moveTo(21f, 4f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                lineToRelative(2.24f, -2.24f)
                arcTo(6.003f, 6.003f, 0f, false, true, 19f, 12f)
                arcToRelative(5.99f, 5.99f, 0f, false, true, -4f, 5.65f)
                verticalLineToRelative(2.09f)
                curveToRelative(3.45f, -0.89f, 6f, -4.01f, 6f, -7.74f)
                curveToRelative(0f, -2.21f, -0.91f, -4.2f, -2.36f, -5.64f)
                lineTo(21f, 4f)
                close()
                moveToRelative(-10f, 9f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _SyncProblem!!
    }

@Suppress("ObjectPropertyName")
private var _SyncProblem: ImageVector? = null
