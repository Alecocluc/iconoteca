package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hellyhansen: ImageVector
    get() {
        if (_Hellyhansen != null) {
            return _Hellyhansen!!
        }
        _Hellyhansen = ImageVector.Builder(
            name = "Hellyhansen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.912f, 5.945f)
                arcToRelative(1.089f, 1.089f, 0f, true, false, -0.002f, 2.178f)
                arcToRelative(1.089f, 1.089f, 0f, false, false, 0.002f, -2.178f)
                close()
                moveToRelative(0.012f, 0.242f)
                arcToRelative(0.85f, 0.85f, 0f, true, true, 0f, 1.7f)
                arcToRelative(0.85f, 0.85f, 0f, false, true, 0f, -1.7f)
                close()
                moveToRelative(-0.332f, 0.375f)
                verticalLineToRelative(0.952f)
                horizontalLineToRelative(0.18f)
                verticalLineToRelative(-0.352f)
                horizontalLineToRelative(0.171f)
                lineToRelative(0.184f, 0.352f)
                horizontalLineToRelative(0.207f)
                lineToRelative(-0.213f, -0.385f)
                curveToRelative(0.046f, -0.017f, 0.19f, -0.067f, 0.19f, -0.28f)
                curveToRelative(0f, -0.166f, -0.12f, -0.287f, -0.323f, -0.287f)
                horizontalLineToRelative(-0.396f)
                close()
                moveToRelative(0.18f, 0.157f)
                horizontalLineToRelative(0.167f)
                curveToRelative(0.124f, 0f, 0.184f, 0.057f, 0.184f, 0.144f)
                curveToRelative(0f, 0.089f, -0.065f, 0.143f, -0.156f, 0.143f)
                horizontalLineToRelative(-0.196f)
                verticalLineToRelative(-0.287f)
                close()
                moveTo(0f, 7.039f)
                verticalLineToRelative(11.016f)
                horizontalLineToRelative(3.684f)
                verticalLineToRelative(-3.78f)
                horizontalLineToRelative(3.523f)
                verticalLineToRelative(3.78f)
                horizontalLineToRelative(1.42f)
                lineToRelative(2.15f, -11.016f)
                horizontalLineTo(7.221f)
                verticalLineToRelative(3.854f)
                horizontalLineTo(3.695f)
                verticalLineTo(7.039f)
                horizontalLineTo(0f)
                close()
                moveToRelative(12.127f, 0f)
                lineTo(9.988f, 18.055f)
                horizontalLineToRelative(3.545f)
                verticalLineTo(14.2f)
                horizontalLineToRelative(3.524f)
                verticalLineToRelative(3.854f)
                horizontalLineToRelative(3.697f)
                verticalLineTo(7.039f)
                horizontalLineTo(17.07f)
                verticalLineToRelative(3.78f)
                horizontalLineToRelative(-3.525f)
                verticalLineToRelative(-3.78f)
                horizontalLineToRelative(-1.418f)
                close()
            }
        }.build()
        return _Hellyhansen!!
    }

@Suppress("ObjectPropertyName")
private var _Hellyhansen: ImageVector? = null
