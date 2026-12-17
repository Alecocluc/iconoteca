package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Orcid: ImageVector
    get() {
        if (_Orcid != null) {
            return _Orcid!!
        }
        _Orcid = ImageVector.Builder(
            name = "Orcid",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.372f, 0f, 0f, 5.372f, 0f, 12f)
                reflectiveCurveToRelative(5.372f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.372f, 12f, -12f)
                reflectiveCurveTo(18.628f, 0f, 12f, 0f)
                close()
                moveTo(7.369f, 4.378f)
                curveToRelative(0.525f, 0f, 0.947f, 0.431f, 0.947f, 0.947f)
                reflectiveCurveToRelative(-0.422f, 0.947f, -0.947f, 0.947f)
                arcToRelative(0.95f, 0.95f, 0f, false, true, -0.947f, -0.947f)
                curveToRelative(0f, -0.525f, 0.422f, -0.947f, 0.947f, -0.947f)
                close()
                moveToRelative(-0.722f, 3.038f)
                horizontalLineToRelative(1.444f)
                verticalLineToRelative(10.041f)
                horizontalLineTo(6.647f)
                verticalLineTo(7.416f)
                close()
                moveToRelative(3.562f, 0f)
                horizontalLineToRelative(3.9f)
                curveToRelative(3.712f, 0f, 5.344f, 2.653f, 5.344f, 5.025f)
                curveToRelative(0f, 2.578f, -2.016f, 5.025f, -5.325f, 5.025f)
                horizontalLineToRelative(-3.919f)
                verticalLineTo(7.416f)
                close()
                moveToRelative(1.444f, 1.303f)
                verticalLineToRelative(7.444f)
                horizontalLineToRelative(2.297f)
                curveToRelative(3.272f, 0f, 4.022f, -2.484f, 4.022f, -3.722f)
                curveToRelative(0f, -2.016f, -1.284f, -3.722f, -4.097f, -3.722f)
                horizontalLineToRelative(-2.222f)
                close()
            }
        }.build()
        return _Orcid!!
    }

@Suppress("ObjectPropertyName")
private var _Orcid: ImageVector? = null
