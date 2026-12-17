package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.Worktree: ImageVector
    get() {
        if (_Worktree != null) {
            return _Worktree!!
        }
        _Worktree = ImageVector.Builder(
            name = "Worktree",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.854f, 14.8542f)
                lineTo(14.854f, 12.8542f)
                curveTo(15.049f, 12.6592f, 15.049f, 12.3422f, 14.854f, 12.1472f)
                lineTo(12.854f, 10.1472f)
                curveTo(12.659f, 9.95223f, 12.342f, 9.95223f, 12.147f, 10.1472f)
                curveTo(11.952f, 10.3422f, 11.952f, 10.6592f, 12.147f, 10.8542f)
                lineTo(13.293f, 12.0002f)
                horizontalLineTo(8.5f)
                curveTo(8.225f, 12.0002f, 8f, 11.7752f, 8f, 11.5002f)
                verticalLineTo(5.50023f)
                curveTo(8f, 5.22523f, 8.225f, 5.00023f, 8.5f, 5.00023f)
                horizontalLineTo(13.293f)
                lineTo(12.147f, 6.14623f)
                curveTo(12.049f, 6.24423f, 12.001f, 6.37223f, 12.001f, 6.50023f)
                curveTo(12.001f, 6.62823f, 12.05f, 6.75623f, 12.147f, 6.85423f)
                curveTo(12.342f, 7.04923f, 12.659f, 7.04923f, 12.854f, 6.85423f)
                lineTo(14.854f, 4.85423f)
                curveTo(15.049f, 4.65923f, 15.049f, 4.34223f, 14.854f, 4.14723f)
                lineTo(12.854f, 2.14723f)
                curveTo(12.659f, 1.95223f, 12.342f, 1.95223f, 12.147f, 2.14723f)
                curveTo(11.952f, 2.34223f, 11.952f, 2.65923f, 12.147f, 2.85423f)
                lineTo(13.293f, 4.00023f)
                horizontalLineTo(8.5f)
                curveTo(7.673f, 4.00023f, 7f, 4.67323f, 7f, 5.50023f)
                verticalLineTo(8.00023f)
                horizontalLineTo(1.5f)
                curveTo(1.224f, 8.00023f, 1f, 8.22423f, 1f, 8.50023f)
                curveTo(1f, 8.77623f, 1.224f, 9.00023f, 1.5f, 9.00023f)
                horizontalLineTo(7f)
                verticalLineTo(11.5002f)
                curveTo(7f, 12.3272f, 7.673f, 13.0002f, 8.5f, 13.0002f)
                horizontalLineTo(13.293f)
                lineTo(12.147f, 14.1462f)
                curveTo(12.049f, 14.2442f, 12.001f, 14.3722f, 12.001f, 14.5002f)
                curveTo(12.001f, 14.6282f, 12.05f, 14.7562f, 12.147f, 14.8542f)
                curveTo(12.342f, 15.0492f, 12.659f, 15.0492f, 12.854f, 14.8542f)
                close()
            }
        }.build()
        return _Worktree!!
    }

@Suppress("ObjectPropertyName")
private var _Worktree: ImageVector? = null
